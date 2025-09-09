package com.api.licitacoes.model.usecase.Company;


import com.api.licitacoes.model.entity.Company;
import com.api.licitacoes.exception.DomainException;
import com.api.licitacoes.model.repository.CompanyRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateCompanyUseCase {

    private final CompanyRepository companyRepository;


    public CreateCompanyUseCase(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public Company execute(Company company) {
        companyRepository
                .findByTaxId(company.getTaxId())
                .ifPresent((comp) -> {
                    throw new DomainException("Company already exists: " + comp.getTaxId());
                });

        return companyRepository.save(company);

    }
}
